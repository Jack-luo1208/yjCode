function useReducer(arg0, arg1, arg2) {
  const tmp = closure_1_207();
  let tmp2 = arg1;
  if (undefined < arg2) {
    const tmp3 = arg2(arg1);
    tmp2 = tmp3;
    if (closure_1_198) {
      closure_1_93(true);
      arg2(arg1);
      closure_1_93(false);
      tmp2 = tmp3;
    }
  }
  tmp.baseState = tmp2;
  tmp.memoizedState = tmp2;
  const obj = { pending: null, lanes: 0, dispatch: null, lastRenderedReducer: arg0, lastRenderedState: tmp2 };
  tmp.queue = obj;
  const bindResult = closure_1_231.bind(null, closure_1_193, obj);
  obj.dispatch = bindResult;
  const items = [, ];
  items[0] = tmp.memoizedState;
  items[1] = bindResult;
  return items;
}
