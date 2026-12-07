function readLoaderData(arg0, arg1, arg2) {
  let store;
  ({ client: closure_0, store } = arg0);
  closure_1 = store;
  closure_2 = arg1;
  closure_3 = arg2;
  closure_4 = undefined;
  closure_5 = undefined;
  const value = store.get(arg1);
  closure_4 = value;
  if (value instanceof Promise) {
    return value;
  } else if (value) {
    if ("error" in value) {
      const _queueMicrotask = queueMicrotask;
      queueMicrotask(() => { /* body not rendered: F9500 */ });
      throw value.error;
    } else {
      return value.data;
    }
  } else {
    const self = this;
    const self2 = this;
    const promise = new Promise(() => { /* body not rendered: F9501 */ });
    closure_5 = promise;
    const result = store.set(arg1, promise);
    return promise;
  }
}
