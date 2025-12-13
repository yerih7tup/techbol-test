package com.techbol.test.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0016J\u000e\u0010\f\u001a\u00020\rH\u0082@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/techbol/test/data/repository/UserRepositoryImpl;", "Lcom/techbol/test/domain/repository/UserRepository;", "apiService", "Lcom/techbol/test/data/remote/ApiService;", "userDao", "Lcom/techbol/test/data/local/database/UserDao;", "<init>", "(Lcom/techbol/test/data/remote/ApiService;Lcom/techbol/test/data/local/database/UserDao;)V", "getUsers", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/techbol/test/domain/User;", "refreshUsers", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_debug"})
public final class UserRepositoryImpl implements com.techbol.test.domain.repository.UserRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.techbol.test.data.remote.ApiService apiService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.techbol.test.data.local.database.UserDao userDao = null;
    
    @javax.inject.Inject()
    public UserRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.techbol.test.data.remote.ApiService apiService, @org.jetbrains.annotations.NotNull()
    com.techbol.test.data.local.database.UserDao userDao) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.techbol.test.domain.User>> getUsers() {
        return null;
    }
    
    private final java.lang.Object refreshUsers(kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}