package br.com.dio.budgeting;

import com.openai.models.audio.AudioResponseFormat;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.ai.audio.transcription.AudioTranscriptionPrompt;
import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.ai.openai.OpenAiAudioTranscriptionOptions;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "OPENAI_API_KEY", matches = ".+")
public class OpenAiTranscriptionModelIT {
    @Autowired
    OpenAiAudioTranscriptionModel model;

    @ParameterizedTest
    @CsvSource({
            "audio-1.mp3, 120 reais",
            "audio-2.mp3, 35 reais",
            "audio-3.mp3, 45 reais",
            "audio-4.mp3, 300 reais",
            "audio-5.mp3, 700 reais",
            "audio-6.mp3, 55 reais"
    })
    void should_contain_expect_keywords_when_audio_file_are_processing(String fileName, String expectedWord) {
        var recording = new ClassPathResource("audio/" + fileName);

        var options = OpenAiAudioTranscriptionOptions.builder()
                .responseFormat(AudioResponseFormat.TEXT)
                .build();

        var transcriptionPrompt = new AudioTranscriptionPrompt(recording, options);

        var response = model.call(transcriptionPrompt);

        String transcriptionText = response.getResult().getOutput();

        assertThat(transcriptionText).contains(expectedWord);

    }


}
