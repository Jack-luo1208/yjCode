function f8631(arg0) {
  let targetRouteContextKey;
  let tmp2;
  try {
    tmp2 = closure_1_0;
    targetRouteContextKey = arg0.targetRouteContextKey;
  } catch (e) {
    let contextKey;
    if (tmp2 != null) {
      contextKey = tmp2.contextKey;
    }
    return targetRouteContextKey !== contextKey;
  }
}
