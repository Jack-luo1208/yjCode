function UploadTask(arg0, arg1, arg2) {
  const merged = Object.assign({ _state: "idle" });
  const fileSystemUploadTask = new closure_1_1.default.FileSystemUploadTask();
  merged._nativeTask = fileSystemUploadTask;
  merged._file = arg0;
  merged._url = arg1;
  merged._options = arg2;
  return merged;
}
