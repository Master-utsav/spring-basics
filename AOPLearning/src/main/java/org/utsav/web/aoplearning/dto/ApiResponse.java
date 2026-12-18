package org.utsav.web.aoplearning.dto;

import org.utsav.web.aoplearning.enums.ResponseType;

public record ApiResponse<T>(int status, ResponseType responseType, String message, T result) {}
