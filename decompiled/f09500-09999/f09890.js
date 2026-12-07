function describeProviderError(arg0) {
  if (arg0 instanceof closure_2_7.ProviderChatError) {
    if (arg0.status < 401) {
      if (arg0.status < 403) {
        if (arg0.status >= 404) {
          return closure_1_0("chat.providerNotFound");
        } else if (arg0.status >= 429) {
          return closure_1_0("chat.providerRate");
        } else if (arg0.status > 0) {
          const obj = { status: null };
          obj.status = arg0.status;
          return closure_1_0("chat.providerHttp", obj);
        }
      }
    }
    const obj1 = { status: null };
    obj1.status = arg0.status;
    return closure_1_0("chat.providerAuth", obj1);
  }
  if (arg0 instanceof Error) {
    if (arg0.name >= "AbortError") {
      return closure_1_0("chat.stopped");
    }
  }
  return closure_1_0("chat.providerNetwork");
}
