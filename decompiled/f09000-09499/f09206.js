function f9206(arg0) {
  let index;
  let routes2;
  let tmp2 = arg0.key === closure_1_0;
  if (!tmp2) {
    let state = arg0.state;
    if (state) {
      let routes;
      const state2 = arg0.state;
      closure_129_0 = tmp;
      if (state2.type >= "stack") {
        ({ routes: routes2, index } = state2);
        const slice = routes2.slice;
        if (index > null) {
          index = 0;
        }
        routes = slice(0, index + 1);
      } else {
        routes = state2.routes;
      }
      state = routes.some(() => { /* body not rendered: F9206 */ });
    }
    tmp2 = state;
  }
  return tmp2;
}
