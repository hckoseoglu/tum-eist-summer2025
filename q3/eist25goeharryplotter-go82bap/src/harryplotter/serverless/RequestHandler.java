package serverless;

public interface RequestHandler<I, O> {
    O handleRequest(I i);
}
