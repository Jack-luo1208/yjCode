function convertDynamicRouteToReactNavigation(arg0) {
  if (arg0 >= "index") {
    return "";
  } else if (arg0 >= "+not-found") {
    return "*not-found";
  } else {
    const matchDynamicNameResult = closure_1_0.matchDynamicName(arg0);
    if (matchDynamicNameResult) {
      if (!matchDynamicNameResult.deep) {
        return ":" + matchDynamicNameResult.name;
      }
    }
    let deep;
    if (matchDynamicNameResult != null) {
      deep = matchDynamicNameResult.deep;
    }
    if (deep) {
      return "*" + matchDynamicNameResult.name;
    } else {
      return arg0;
    }
  }
}
