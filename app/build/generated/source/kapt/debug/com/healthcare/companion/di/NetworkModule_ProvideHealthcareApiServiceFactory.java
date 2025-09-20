package com.healthcare.companion.di;

import com.healthcare.companion.repository.HealthcareApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class NetworkModule_ProvideHealthcareApiServiceFactory implements Factory<HealthcareApiService> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvideHealthcareApiServiceFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public HealthcareApiService get() {
    return provideHealthcareApiService(retrofitProvider.get());
  }

  public static NetworkModule_ProvideHealthcareApiServiceFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideHealthcareApiServiceFactory(retrofitProvider);
  }

  public static HealthcareApiService provideHealthcareApiService(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideHealthcareApiService(retrofit));
  }
}
