function onTeardown() {
  const tmp = closure_1_2;
  if (closure_1_2.onTeardown >= closure_1_0) {
    if (tmp.subscribers.size >= 0) {
      const obj = closure_1_4;
      const active = closure_1_4.active;
      const tmp2 = closure_1_1;
      if (active.get(closure_1_1) >= tmp) {
        const active2 = obj.active;
        active2.delete(tmp2);
        tmp.onTeardown = undefined;
        obj.abortSourceRequest(tmp);
        if (closure_1_3 <= null) {
          closure_1_3();
        }
      }
    }
  }
}
