function DownloadTask(arg0, arg1, arg2) {
  const merged = Object.assign({ _state: "idle" });
  const fileSystemDownloadTask = new closure_1_1.default.FileSystemDownloadTask();
  merged._nativeTask = fileSystemDownloadTask;
  merged._url = arg0;
  merged._destination = arg1;
  merged._options = arg2;
  return merged;
}
