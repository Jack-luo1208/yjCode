function watch(arg0, arg1) {
  let FileSystemWatcher;
  let self;
  try {
    FileSystemWatcher = closure_1_3.FileSystemWatcher;
    self = this;
  } catch (e) {
    const self2 = this;
    const self3 = this;
    const fileSystemWatcher = new FileSystemWatcher(self.uri, arg0, arg1, function() { /* body not rendered: F9821 */ });
    return fileSystemWatcher;
  }
}
