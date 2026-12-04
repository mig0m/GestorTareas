package com.codurance.training.tasks.application;

import com.codurance.training.tasks.domain.IdentificadorTarea;

public interface GeneradorIdentificadores {
    IdentificadorTarea siguiente();
}