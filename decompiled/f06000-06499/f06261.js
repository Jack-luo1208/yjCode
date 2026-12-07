function createLoaderContextValue(arg0) {
  const obj = { client: arg0, store: null };
  const loaderSuspenseStore = new closure_1_3.LoaderSuspenseStore();
  obj.store = loaderSuspenseStore;
  return obj;
}
