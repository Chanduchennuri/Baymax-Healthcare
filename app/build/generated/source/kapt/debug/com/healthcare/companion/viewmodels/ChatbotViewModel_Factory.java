package com.healthcare.companion.viewmodels;

import com.healthcare.companion.repository.ChatbotRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class ChatbotViewModel_Factory implements Factory<ChatbotViewModel> {
  private final Provider<ChatbotRepository> repositoryProvider;

  public ChatbotViewModel_Factory(Provider<ChatbotRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ChatbotViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static ChatbotViewModel_Factory create(Provider<ChatbotRepository> repositoryProvider) {
    return new ChatbotViewModel_Factory(repositoryProvider);
  }

  public static ChatbotViewModel newInstance(ChatbotRepository repository) {
    return new ChatbotViewModel(repository);
  }
}
