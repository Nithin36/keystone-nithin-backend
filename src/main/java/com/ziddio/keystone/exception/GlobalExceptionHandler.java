package com.ziddio.keystone.exception;

import com.ziddio.keystone.domain.dto.response.ApiErrorDto;
import com.ziddio.keystone.domain.dto.response.ApiResponseDto;
import org.hibernate.TransientPropertyValueException;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    @ExceptionHandler(InternalAuthenticationServiceException.class)
    public ApiResponseDto<?> handleInternalAuthenticationException(
            InternalAuthenticationServiceException ex) {

        ApiResponseDto<?> response = new ApiResponseDto<>();

        response.setStatus(false);
        response.setMessage("Invalid email or password");

        log.warn("Authentication failed: {}", ex.getMessage());

        return response;
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponseDto<?> handleInvalidArgument(MethodArgumentNotValidException Ex){
        log.error("Unexpected Exception", Ex);
        ApiResponseDto<?> apiResponseDto = new  ApiResponseDto<>();
        List<ApiErrorDto> errors = new ArrayList<>();
        Ex.getBindingResult().getFieldErrors().forEach(error->
        {
            ApiErrorDto errorDto = new ApiErrorDto(error.getField(),error.getDefaultMessage());
            errors.add(errorDto);

        });
        apiResponseDto.setStatus(false);
        apiResponseDto.setErrors(errors);
        return apiResponseDto;

    }
    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(ResourceAlreadyExistException.class)
    protected ApiResponseDto<?> alreadyExistException(ResourceAlreadyExistException ex) {
        ApiResponseDto<?> apiResponseDto = new  ApiResponseDto<>();
        apiResponseDto.setStatus(false);
        apiResponseDto.setMessage(ex.getMessage());
        return  apiResponseDto;
    }

    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    @ExceptionHandler(BadCredentialsException.class)
    public ApiResponseDto<?> handleBadCredentials(
            BadCredentialsException ex) {

        ApiResponseDto<?> response = new ApiResponseDto<>();

        response.setStatus(false);
        response.setMessage("Invalid email or password");

        return response;
    }
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(ResourceNotFoundException.class)
    protected ApiResponseDto<?> notFoundException(ResourceNotFoundException ex) {
        List<ApiErrorDto> errors = new ArrayList<>();
        ApiResponseDto<?> apiResponseDto = new  ApiResponseDto<>();
        ApiErrorDto apiErrorDto=new ApiErrorDto(ex.getMessage(),"Please provide a valid id");
        errors.add(apiErrorDto);
        apiResponseDto.setStatus(false);
        apiResponseDto.setErrors(errors);
        return  apiResponseDto;
    }
    //TransientPropertyValueException
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(TransientPropertyValueException.class)
    protected ApiResponseDto<Object> transientPropertyValueException(TransientPropertyValueException ex) {
        List<ApiErrorDto> errors = new ArrayList<>();
        ApiResponseDto<Object> apiResponseDto = new  ApiResponseDto<>();
        ApiErrorDto apiErrorDto=new ApiErrorDto(ex.getMessage(),"Internal Server Error");
        errors.add(apiErrorDto);
        apiResponseDto.setStatus(false);
        apiResponseDto.setErrors(errors);
        return apiResponseDto;
    }
    /**
     * Catch all unhandled exceptions
     */
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public ApiResponseDto<?> handleAllExceptions(Exception ex) {

        ApiResponseDto<Object> response = new ApiResponseDto<>();
        List<ApiErrorDto> errors = new ArrayList<>();
        response.setStatus(false);
        response.setMessage("Internal Server Error");
        log.error("Unexpected Exception", ex);
        return response;
    }

}

