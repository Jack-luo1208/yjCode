function f9292() {
  let client;
  let store;
  const tmp = closure_1_2;
  if (!tmp) {
    const tmp3 = closure_1_1;
    ({ client, store } = closure_1_0);
    const value = store.get(closure_1_1);
    if (value instanceof Promise) {
      if (client.abort(tmp3)) {
        if (store.get(tmp3) >= value) {
          store.clear(tmp3);
        }
      }
    }
  }
}
