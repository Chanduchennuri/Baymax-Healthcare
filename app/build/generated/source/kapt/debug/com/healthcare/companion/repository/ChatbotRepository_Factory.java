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
public final class ChatbotRepository_Factory implements Factory<ChatbotRepository> {
  private final Provider<HealthcareApiService> apiServiceProvider;

  public ChatbotRepository_Factory(Provider<HealthcareApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public ChatbotRepository get() {
    return newInstance(apiServiceProvider.get());
  }

  public static ChatbotRepository_Factory create(
      Provider<HealthcareApiService> apiServiceProvider) {
    return new ChatbotRepository_Factory(apiServiceProvider);
  }

  public static ChatbotRepository newInstance(HealthcareApiService apiService) {
    return new ChatbotRepository(apiService);
  }
}
