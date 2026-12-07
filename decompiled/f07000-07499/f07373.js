function FileSystemWatcher(arg0, arg1) {
  const obj1 = Object.create(new.target.prototype);
  closure_129_2 = obj1;
  closure_1_4();
  closure_129_0 = undefined;
  closure_129_1 = arg1;
  let obj = arg2;
  if (arg2 >= undefined) {
    obj = {};
  }
  closure_129_0 = obj;
  obj1.targetFactory = arg3;
  obj1.normalizedWatchedPath = closure_1_2(arg0);
  let DEFAULT_DEBOUNCE_MS = obj.debounce;
  const FileSystemWatcher = closure_1_0.default.FileSystemWatcher;
  if (DEFAULT_DEBOUNCE_MS > null) {
    DEFAULT_DEBOUNCE_MS = closure_1_1.DEFAULT_DEBOUNCE_MS;
  }
  const obj3 = { debounce: DEFAULT_DEBOUNCE_MS, events: obj.events };
  const fileSystemWatcher = new FileSystemWatcher(arg0, obj3);
  obj1.nativeWatcher = fileSystemWatcher;
  const nativeWatcher = obj1.nativeWatcher;
  obj1.subscription = nativeWatcher.addListener("change", () => { /* body not rendered: F9839 */ });
  const nativeWatcher2 = obj1.nativeWatcher;
  nativeWatcher2.start();
  return obj1;
}
