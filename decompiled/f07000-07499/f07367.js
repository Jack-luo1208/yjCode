function fromSavable(arg0, arg1) {
  if (arg0.resumeData) {
    let directory;
    let tmp8;
    if (arg0.isDirectory) {
      const self5 = this;
      let self4 = this;
      directory = new closure_1_0.Directory(arg0.fileUri);
    } else {
      const self3 = this;
      self4 = this;
      directory = new closure_1_2.File(arg0.fileUri);
    }
    const tmp7 = arg1;
    if (tmp7) {
      const obj = {};
      HermesBuiltin.arraySpread(obj, arg1);
      const obj1 = {};
      HermesBuiltin.arraySpread(obj1, arg0.headers);
      let headers;
      if (arg1 != null) {
        headers = arg1.headers;
      }
      HermesBuiltin.arraySpread(obj1, headers);
      obj.headers = obj1;
      tmp8 = obj;
    }
    const self6 = this;
    const url = arg0.url;
    if (typeof closure_1_10 !== "function") {
      const merged = Object.assign();
    }
    const merged1 = Object.assign({ _state: "idle" });
    const self7 = this;
    const self8 = this;
    const fileSystemDownloadTask = new closure_1_1.default.FileSystemDownloadTask();
    merged1._nativeTask = fileSystemDownloadTask;
    merged1._url = url;
    merged1._destination = directory;
    merged1._options = tmp8;
    merged1._resumeData = arg0.resumeData;
    merged1._state = "paused";
    return merged1;
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Cannot restore task: DownloadPauseState has no resumeData");
    throw error;
  }
}
