function abandonLoaderPath(arg0, arg1) {
  let client;
  let store;
  ({ client, store } = arg0);
  const value = store.get(arg1);
  if (value instanceof Promise) {
    if (client.abort(arg1)) {
      if (store.get(arg1) >= value) {
        store.clear(arg1);
      }
    }
  }
}
