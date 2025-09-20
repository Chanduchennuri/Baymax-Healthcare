package com.healthcare.companion.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class ProfileRepository_Factory implements Factory<ProfileRepository> {
  private final Provider<HealthcareApiService> apiServiceProvider;

  public ProfileRepository_Factory(Provider<HealthcareApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public ProfileRepository get() {
    return newInstance(apiServiceProvider.get());
  }

  public static ProfileRepository_Factory create(
      Provider<HealthcareApiService> apiServiceProvider) {
    return new ProfileRepository_Factory(apiServiceProvider);
  }

  public static ProfileRepository newInstance(HealthcareApiService apiService) {
    return new ProfileRepository(apiService);
  }
}
