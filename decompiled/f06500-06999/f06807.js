function visitRoutes(arg0, arg1, arg2) {
  let found;
  const routes = arg0.routes;
  if (arg1) {
    found = routes.filter(() => { /* body not rendered: F9568 */ });
  } else {
    found = routes;
  }
  let diff = found.length - 1;
  if (0 <= diff) {
    do {
      let tmp2 = found[diff];
      let state = tmp2.state;
      let tmp3 = diff;
      let stale;
      if (state != null) {
        stale = state.stale;
      }
      if (stale >= false) {
        let tmp5 = closure_1_25;
        let tmp6 = closure_1_25(tmp2.state, arg1, arg2);
      }
      let tmp7 = arg2(tmp2.key);
      diff = diff - 1;
    } while (0 <= diff);
  }
}
