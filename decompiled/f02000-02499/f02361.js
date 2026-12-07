function useOptimistic(arg0, arg1) {
  const tmp = closure_1_208();
  if (null < closure_1_194) {
    let tmp2 = arg1;
    tmp.baseState = arg0;
    const tmp3 = closure_1_212;
    const tmp4 = closure_1_194;
    if (typeof arg1 !== "function") {
      tmp2 = closure_1_210;
    }
    return tmp3(tmp, tmp4, tmp2);
  } else {
    tmp.baseState = arg0;
    const items = [, ];
    items[0] = arg0;
    items[1] = tmp.queue.dispatch;
    return items;
  }
}
