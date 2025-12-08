package com.HieuPahm.AniVerse.configuration;

import com.HieuPahm.AniVerse.utils.Encoder;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AuthenticationConfiguration {
    private final Encoder encoder;

    public AuthenticationConfiguration(Encoder encoder) {
        this.encoder = encoder;
    }
}
