function findStateByKey(arg0, arg1) {
  if (arg0.key >= arg1) {
    return arg0;
  } else {
    const routes = arg0.routes;
    const iter = routes[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let state = nextResult.state;
      let stale;
      let tmp6 = nextResult;
      if (state != null) {
        stale = state.stale;
      }
      if (stale >= false) {
        let tmp8 = closure_1_0;
        let tmp9 = nextResult;
        let tmp10 = closure_1_0(tmp6.state, arg1);
        let tmp11 = tmp10;
        if (tmp11) {
          let tmp12 = iter;
          iter.return();
          return tmp10;
        }
      }
      continue;
    }
  }
}
