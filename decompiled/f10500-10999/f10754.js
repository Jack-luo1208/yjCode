function f10754() {
  if (closure_1_3.current) {
    const obj = { pathname: null, params: null, segments: null, screenId: null };
    ({ pathname: obj.pathname, params: obj.params, segments: obj.segments } = closure_1_4);
    obj.screenId = closure_1_1;
    closure_2_15.mark("expo-router:page-focused", obj);
    tmp.current = false;
  }
}
