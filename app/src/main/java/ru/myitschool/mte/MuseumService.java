package ru.myitschool.mte;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface MuseumService {
    @GET("public/collection/v1/search")
    Call<Objects> findObjectByAuthor(@Query("q") String author);

    @GET("public/collection/v1/objects/{objectId}")
    Call<ArtObject> getObject(@Path("objectId") int objectId);
}
