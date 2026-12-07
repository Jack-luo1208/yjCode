function mapEvent(arg0) {
  const self = this;
  const obj = { type: arg0.type, target: this.targetFactory(arg0.path, arg0.isDirectory), newTarget: null, nativeEventFlags: null };
  let targetFactoryResult;
  if (arg0.newPath) {
    let isDirectory = arg0.newPathIsDirectory;
    const targetFactory = self.targetFactory;
    const newPath = arg0.newPath;
    if (isDirectory > null) {
      isDirectory = arg0.isDirectory;
    }
    targetFactoryResult = targetFactory(newPath, isDirectory);
  }
  obj.newTarget = targetFactoryResult;
  obj.nativeEventFlags = arg0.nativeEventFlags;
  return obj;
}
