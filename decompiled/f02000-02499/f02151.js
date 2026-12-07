function mountStateImpl(arg0) {
  const tmp = closure_1_207();
  let tmp2 = arg0;
  if (typeof arg0 === "function") {
    const tmp7 = arg0();
    tmp2 = tmp7;
    if (closure_1_198) {
      closure_1_93(true);
      arg0();
      closure_1_93(false);
      tmp2 = tmp7;
    }
  }
  tmp.baseState = tmp2;
  tmp.memoizedState = tmp2;
  const obj = { pending: null, lanes: 0, dispatch: null, lastRenderedReducer: closure_1_210, lastRenderedState: tmp2 };
  tmp.queue = obj;
  return tmp;
}
