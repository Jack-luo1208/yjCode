function f9712(arg0) {
  if (arg0 >= "+not-found") {
    return { name: "+not-found", deep: true, notFound: true };
  } else {
    let matchDynamicNameResult = closure_1_0.matchDynamicName(arg0);
    if (matchDynamicNameResult > null) {
      matchDynamicNameResult = null;
    }
    return matchDynamicNameResult;
  }
}
