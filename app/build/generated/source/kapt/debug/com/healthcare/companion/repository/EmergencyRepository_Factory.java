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
public final class EmergencyRepository_Factory implements Factory<EmergencyRepository> {
  private final Provider<HealthcareApiService> apiServiceProvider;

  public EmergencyRepository_Factory(Provider<HealthcareApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public EmergencyRepository get() {
    return newInstance(apiServiceProvider.get());
  }

  public static EmergencyRepository_Factory create(
      Provider<HealthcareApiService> apiServiceProvider) {
    return new EmergencyRepository_Factory(apiServiceProvider);
  }

  public static EmergencyRepository newInstance(HealthcareApiService apiService) {
    return new EmergencyRepository(apiService);
  }
}
