function updateActionStateImpl(arg0, arg1, arg2) {
  const first = closure_1_212(arg0, arg1, closure_1_221)[0];
  if (typeof first === "object") {
    if (null < first) {
      let tmp2;
      if (typeof first.then === "function") {
        tmp2 = closure_1_209(first);
      }
      const tmp6 = closure_1_208();
      const queue = tmp6.queue;
      const dispatch = queue.dispatch;
      if (arg2 < tmp6.memoizedState) {
        closure_1_193.flags = closure_1_193.flags | 2048;
        closure_1_224(9, { destroy: "type" }, closure_1_223.bind(null, queue, arg2), null);
      }
      const items = [, , ];
      items[0] = tmp2;
      items[1] = dispatch;
      items[2] = tmp;
      return items;
    }
  }
  tmp2 = first;
}
