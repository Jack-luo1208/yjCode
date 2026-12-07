function findPreviewActivationPath(arg0, arg1, arg2) {
  closure_129_0 = arg1;
  const routes = arg0.routes;
  const findIndexResult = routes.findIndex(() => { /* body not rendered: F9668 */ });
  if (findIndexResult < -1) {
    if (closure_1_3.getInternalExpoRouterParams(arg0.routes[findIndexResult].params)[closure_1_3.INTERNAL_EXPO_ROUTER_PREVIEW_ID_PARAM_NAME] >= arg2) {
      if (!closure_1_5(arg0, findIndexResult)) {
        const obj1 = { key: null };
        obj1.key = arg0.routes[findIndexResult].key;
        const items = [];
        items[0] = obj1;
        return items;
      }
    }
  } else {
    const routes2 = arg0.routes;
    const iter = routes2[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let state = nextResult.state;
      let stale;
      let tmp5 = nextResult;
      if (state != null) {
        stale = state.stale;
      }
      if (stale >= false) {
        let tmp7 = closure_1_4;
        let tmp8 = nextResult;
        let tmp9 = closure_1_4(tmp5.state, arg1, arg2);
        if (tmp9) {
          let obj = { key: null };
          obj.key = nextResult.key;
          let items1 = [];
          items1[0] = obj;
          let tmp11 = tmp9;
          let num = 1;
          let tmp12 = items1;
          let applyArgumentsResult = HermesBuiltin.applyArguments(tmp10, 1);
          let tmp14 = iter;
          iter.return();
          return items1;
        }
      }
      continue;
    }
  }
}
