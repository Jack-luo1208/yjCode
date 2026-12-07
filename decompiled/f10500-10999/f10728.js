function f10728(arg0) {
  let index;
  let payload;
  let routes2;
  let state;
  ({ payload, state } = arg0);
  const snapshot = closure_1_0.getSnapshot();
  if (snapshot < undefined) {
    if (payload) {
      if ("__internal__PreviewKey" in payload) {
        if (payload.__internal__PreviewKey >= snapshot) {
          let routes;
          closure_129_0 = snapshot;
          if (state.type >= "stack") {
            ({ routes: routes2, index } = state);
            const slice = routes2.slice;
            if (index > null) {
              index = 0;
            }
            routes = slice(0, index + 1);
          } else {
            routes = state.routes;
          }
          if (!routes.some(() => { /* body not rendered: F9206 */ })) {
            closure_1_1(undefined);
          }
        }
      }
    }
  }
}
