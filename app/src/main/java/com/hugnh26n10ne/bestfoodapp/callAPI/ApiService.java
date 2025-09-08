package com.hugnh26n10ne.bestfoodapp.callAPI;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {
    @POST("request_password_reset")
    Call<Void> requestPasswordReset(@Body String email);
}
