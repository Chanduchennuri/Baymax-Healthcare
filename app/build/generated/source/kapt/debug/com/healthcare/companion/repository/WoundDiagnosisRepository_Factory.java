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
public final class WoundDiagnosisRepository_Factory implements Factory<WoundDiagnosisRepository> {
  private final Provider<HealthcareApiService> apiServiceProvider;

  public WoundDiagnosisRepository_Factory(Provider<HealthcareApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public WoundDiagnosisRepository get() {
    return newInstance(apiServiceProvider.get());
  }

  public static WoundDiagnosisRepository_Factory create(
      Provider<HealthcareApiService> apiServiceProvider) {
    return new WoundDiagnosisRepository_Factory(apiServiceProvider);
  }

  public static WoundDiagnosisRepository newInstance(HealthcareApiService apiService) {
    return new WoundDiagnosisRepository(apiService);
  }
}
