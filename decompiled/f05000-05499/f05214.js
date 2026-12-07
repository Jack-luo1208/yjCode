function spreadParamsAcrossAllStates(arg0, arg1) {
  while (arg0) {
    let first = arg0.routes[0];
    let _Object = Object;
    first.params = Object.assign({}, first.params, arg1);
  }
}
