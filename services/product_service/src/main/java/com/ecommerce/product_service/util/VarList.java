package com.ecommerce.product_service.util;

public class VarList {

    // Success Codes
    public static final int SUCCESS_OK              = 200; // Request succeeded
    public static final int SUCCESS_CREATED         = 201; // Resource created successfully
    public static final int SUCCESS_ACCEPTED        = 202; // Request accepted but processing not complete
    public static final int SUCCESS_NO_CONTENT      = 204; // Request succeeded but no content to return
    public static final int SUCCESS_PARTIAL_CONTENT = 206; // Partial content returned (e.g., pagination)

    // Client Errors
    public static final int ERROR_BAD_REQUEST       = 400; // Validation error, wrong data format
    public static final int ERROR_UNAUTHORIZED      = 401; // Not logged in or invalid token
    public static final int ERROR_FORBIDDEN         = 403; // Logged in but not allowed (role issue)
    public static final int ERROR_NOT_FOUND         = 404; // Resource not found
    public static final int ERROR_METHOD_NOT_ALLOWED = 405; // HTTP method not supported
    public static final int ERROR_CONFLICT          = 409; // Duplicate resource
    public static final int ERROR_GONE              = 410; // Resource permanently deleted
    public static final int ERROR_UNSUPPORTED_MEDIA_TYPE = 415; // Unsupported media type

    // Server Errors
    public static final int ERROR_INTERNAL_SERVER       = 500; // Internal server error
    public static final int ERROR_NOT_IMPLEMENTED       = 501; // Feature not implemented
    public static final int ERROR_SERVICE_UNAVAILABLE   = 503; // Service down or unavailable
    public static final int ERROR_GATEWAY_TIMEOUT       = 504; // Gateway timeout

    // Redirection Codes (optional, sometimes needed)
    public static final int REDIRECT_MOVED_PERMANENTLY  = 301; // Resource moved permanently
    public static final int REDIRECT_FOUND              = 302; // Resource found temporarily
    public static final int REDIRECT_NOT_MODIFIED       = 304; // Resource not modified (caching)
}

