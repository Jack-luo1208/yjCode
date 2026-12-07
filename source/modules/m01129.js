module.exports = function f1131(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let createAbortError;
  try {
    createAbortError = function createAbortError() { /* body not rendered: F7343 */ };
  } catch (e) {
    let tmp10;
    closure_3 = createAbortError;
    closure_4 = function assertNetworkTaskState() { /* body not rendered: F7344 */ };
    closure_5 = function wireNetworkTaskAbortSignal() { /* body not rendered: F7345 */ };
    closure_6 = function wireNetworkTaskProgress() { /* body not rendered: F7346 */ };
    closure_7 = function cleanupNetworkTask() { /* body not rendered: F7347 */ };
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_8;

};
    Object.defineProperty(exports, "UploadTask", obj);
    const _Object3 = Object;
    const obj1 = { enumerable: true, get: null };
    obj1.get = function get() {

  return closure_9;

};
    Object.defineProperty(exports, "DownloadTask", obj1);
    const _module = require(300);
    closure_0 = require(1125);
    const _module1 = require(1126);
    if (!_module1) {
      const obj4 = { default: null };
      obj4.default = _module1;
      tmp10 = obj4;
    } else {
      tmp10 = _module1;
    }
    closure_1 = tmp10;
    closure_2 = require(1127);
    class UploadTask {
      constructor(global, require, importDefault) {
        merged = Object.assign({ _state: "idle" });
        fileSystemUploadTask = new closure_1_1.default.FileSystemUploadTask();
        merged._nativeTask = fileSystemUploadTask;
        merged._file = global;
        merged._url = require;
        merged._options = importDefault;
        return merged;
      }
      uploadAsync() {
        tmp = arguments;
        return BUILTIN_58(function anon_2_uploadAsync() { /* body not rendered: F9832 */ }, this, tmp);
      }
      addListener(global, require) {
        _nativeTask = this._nativeTask;
        return _nativeTask.addListener(global, require);
      }
      release() {
        _nativeTask = this._nativeTask;
        releaseResult = _nativeTask.release();
        return;
      }
      cancel() {
        self = this;
        items = ["completed", "cancelled", "error"];
        if (items.includes(this._state)) {
          return;
        } else {
          str = "cancelled";
          self._state = "cancelled";
          _nativeTask = self._nativeTask;
          cancelResult = _nativeTask.cancel();
          _options = self._options;
          tmp2 = null;
          if (_options != null) {
            signal = _options.signal;
          }
          ({ _subscription, _abortHandler } = self);
          if (_subscription <= null) {
            removeResult = _subscription.remove();
          }
          if (_abortHandler) {
            if (signal) {
              str2 = "abort";
              removed = signal.removeEventListener("abort", _abortHandler);
            }
          }
          self._subscription = undefined;
          self._abortHandler = undefined;
          return;
        }
      }
    }
    const prototype = UploadTask.prototype;
    Object.defineProperty(prototype, "state", { get: function state() { /* body not rendered: F7351 */ }, set: undefined });
    closure_8 = UploadTask;
    closure_10 = undefined;
    class DownloadTask {
      constructor(global, require, importDefault) {
        merged = Object.assign({ _state: "idle" });
        fileSystemDownloadTask = new closure_1_1.default.FileSystemDownloadTask();
        merged._nativeTask = fileSystemDownloadTask;
        merged._url = global;
        merged._destination = require;
        merged._options = importDefault;
        return merged;
      }
      acknowledgeBackgroundCompletionAsync() {
        return BUILTIN_58(function anon_0_acknowledgeBackgroundCompletionAsync() { /* body not rendered: F9833 */ }, this, arguments);
      }
      downloadAsync() {
        return BUILTIN_58(function anon_2_downloadAsync() { /* body not rendered: F9834 */ }, this, arguments);
      }
      pause() {
        self = this;
        closure_0 = this;
        _state = this._state;
        items = ["active"];
        if (items.includes(_state)) {
          _Promise = Promise;
          _nativeTask = self._nativeTask;
          resolved = Promise.resolve(_nativeTask.pause());
          self._pauseRequest = resolved.then(function() {
  var arg0;

  let resumeData;
  const tmp = closure_0;
  if (arg0 != null) {
    resumeData = arg0.resumeData;
  }
  tmp._resumeData = resumeData;

});
          return;
        } else {
          _Error = Error;
          _HermesInternal = HermesInternal;
          str = "\"";
          str2 = "() in state \"";
          str3 = "pause";
          str4 = "Cannot call ";
          tmp = _state;
          self2 = this;
          self3 = this;
          error = new Error("Cannot call " + "pause" + "() in state \"" + _state + "\"");
          tmp3 = error;
          throw error;
        }
      }
      pauseAsync() {
        return BUILTIN_58(function anon_0_pauseAsync() { /* body not rendered: F9836 */ }, this, arguments);
      }
      resumeAsync() {
        tmp = arguments;
        return BUILTIN_58(function anon_2_resumeAsync() { /* body not rendered: F9837 */ }, this, tmp);
      }
      addListener(global, require) {
        _nativeTask = this._nativeTask;
        return _nativeTask.addListener(global, require);
      }
      release() {
        _nativeTask = this._nativeTask;
        releaseResult = _nativeTask.release();
        return;
      }
      cancel() {
        self = this;
        items = ["completed", "cancelled", "error"];
        if (items.includes(this._state)) {
          return;
        } else {
          str = "cancelled";
          self._state = "cancelled";
          self._pauseRequest = undefined;
          _nativeTask = self._nativeTask;
          cancelResult = _nativeTask.cancel();
          _options = self._options;
          tmp2 = null;
          if (_options != null) {
            signal = _options.signal;
          }
          ({ _subscription, _abortHandler } = self);
          if (_subscription <= null) {
            removeResult = _subscription.remove();
          }
          if (_abortHandler) {
            if (signal) {
              str2 = "abort";
              removed = signal.removeEventListener("abort", _abortHandler);
            }
          }
          self._subscription = undefined;
          self._abortHandler = undefined;
          return;
        }
      }
      savable() {
        self = this;
        _state = this._state;
        items = ["paused"];
        if (items.includes(_state)) {
          obj = { url: null, fileUri: null, isDirectory: null, headers: null, resumeData: null };
          obj.url = self._url;
          obj.fileUri = self._destination.uri;
          tmp5 = closure_1_0;
          obj.isDirectory = self._destination instanceof closure_1_0.Directory;
          _options = self._options;
          tmp6 = null;
          headers = undefined;
          if (_options != null) {
            headers = _options.headers;
          }
          obj.headers = headers;
          obj.resumeData = self._resumeData;
          return obj;
        } else {
          tmp = globalThis;
          _Error = Error;
          _HermesInternal = HermesInternal;
          str = "\"";
          str2 = "() in state \"";
          str3 = "savable";
          str4 = "Cannot call ";
          tmp2 = _state;
          self2 = this;
          self3 = this;
          error = new Error("Cannot call " + "savable" + "() in state \"" + _state + "\"");
          tmp4 = error;
          throw error;
        }
      }
      static fromSavable(global, require) {
        if (global.resumeData) {
          if (global.isDirectory) {
            tmp6 = closure_1_0;
            self5 = this;
            self4 = this;
            directory = new closure_1_0.Directory(global.fileUri);
          } else {
            tmp4 = closure_1_2;
            self3 = this;
            self4 = this;
            directory = new closure_1_2.File(global.fileUri);
          }
          tmp7 = require;
          if (tmp7) {
            obj = {};
            tmp9 = obj;
            tmp10 = require;
            arraySpreadResult = HermesBuiltin.arraySpread(obj, require);
            obj1 = {};
            tmp12 = obj1;
            arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, global.headers);
            tmp14 = null;
            headers = undefined;
            if (require != null) {
              headers = require.headers;
            }
            tmp16 = obj1;
            tmp17 = headers;
            arraySpreadResult2 = HermesBuiltin.arraySpread(obj1, headers);
            obj.headers = obj1;
            tmp8 = obj;
          }
          self6 = this;
          tmp19 = closure_1_10;
          url = global.url;
          if (typeof closure_1_10 !== "function") {
            str3 = "Trying to call a non-function";
            merged = Object.assign();
          }
          merged1 = Object.assign({ _state: "idle" });
          tmp21 = closure_1_1;
          self7 = this;
          self8 = this;
          fileSystemDownloadTask = new closure_1_1.default.FileSystemDownloadTask();
          tmp23 = fileSystemDownloadTask;
          merged1._nativeTask = fileSystemDownloadTask;
          merged1._url = url;
          merged1._destination = directory;
          merged1._options = tmp8;
          merged1._resumeData = global.resumeData;
          str2 = "paused";
          merged1._state = "paused";
          return merged1;
        } else {
          tmp = globalThis;
          _Error = Error;
          self = this;
          str = "Cannot restore task: DownloadPauseState has no resumeData";
          self2 = this;
          error = new Error("Cannot restore task: DownloadPauseState has no resumeData");
          tmp3 = error;
          throw error;
        }
      }
      _runDownloadOperation(global) {
        return BUILTIN_58(function anon_2__runDownloadOperation() { /* body not rendered: F9838 */ }, this, arguments);
      }
      _emitFinalProgressEvent(global) {
        _options = this._options;
        onProgress = undefined;
        if (_options != null) {
          onProgress = _options.onProgress;
        }
        if (onProgress) {
          tmp2 = global;
          num = 0;
          if (global > 0) {
            _options2 = this._options;
            obj = { bytesWritten: null, totalBytes: null };
            obj.bytesWritten = global;
            obj.totalBytes = global;
            onProgressResult = _options2.onProgress(obj);
          }
        }
        return;
      }
    }
    const prototype2 = DownloadTask.prototype;
    Object.defineProperty(prototype2, "state", { get: function state() { /* body not rendered: F7357 */ }, set: undefined });
    closure_10 = DownloadTask;
    closure_9 = DownloadTask;
  }
}
