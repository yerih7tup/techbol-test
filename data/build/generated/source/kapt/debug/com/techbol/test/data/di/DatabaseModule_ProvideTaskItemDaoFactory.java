package com.techbol.test.data.di;

import com.techbol.test.data.local.database.AppDatabase;
import com.techbol.test.data.local.database.TaskItemDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class DatabaseModule_ProvideTaskItemDaoFactory implements Factory<TaskItemDao> {
  private final Provider<AppDatabase> appDatabaseProvider;

  private DatabaseModule_ProvideTaskItemDaoFactory(Provider<AppDatabase> appDatabaseProvider) {
    this.appDatabaseProvider = appDatabaseProvider;
  }

  @Override
  public TaskItemDao get() {
    return provideTaskItemDao(appDatabaseProvider.get());
  }

  public static DatabaseModule_ProvideTaskItemDaoFactory create(
      Provider<AppDatabase> appDatabaseProvider) {
    return new DatabaseModule_ProvideTaskItemDaoFactory(appDatabaseProvider);
  }

  public static TaskItemDao provideTaskItemDao(AppDatabase appDatabase) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideTaskItemDao(appDatabase));
  }
}
