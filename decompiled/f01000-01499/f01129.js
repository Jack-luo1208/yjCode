function f1129(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp5;
  closure_9 = function createAbortError() { /* body not rendered: F7315 */ };
  closure_10 = function parsePickFileOptions() { /* body not rendered: F7316 */ };
  closure_11 = function normalizePreviewFiles() { /* body not rendered: F7317 */ };
  closure_12 = function validateCollectionPreviewOptions() { /* body not rendered: F7318 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F7319 */ } };
  Object.defineProperty(exports, "File", obj);
  closure_0 = require(dependencyMap[0]);
  const _module = require(dependencyMap[1]);
  closure_1 = require(dependencyMap[2]);
  const _module1 = require(dependencyMap[3]);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  closure_2 = tmp5;
  closure_3 = require(dependencyMap[4]);
  closure_4 = require(dependencyMap[5]);
  closure_5 = require(dependencyMap[6]);
  closure_6 = require(dependencyMap[7]);
  closure_7 = require(dependencyMap[8]);
  closure_13 = undefined;
  const FileSystemFile = tmp5.default.FileSystemFile;
  class File extends FileSystemFile {
    constructor() {
      Paths = closure_1_5.Paths;
      join = Paths.join;
      items = [];
      applyArgumentsResult = HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 0);
      tmp1 = new tmp(HermesBuiltin.applyWithNewTarget(items, Paths), items, Paths);
      validatePathResult = tmp1.validatePath();
      return tmp1;
    }
    static canPreview(arg0, arg1) {
      return BUILTIN_58(function anon_0_canPreview() { /* body not rendered: F9823 */ }, this, arguments);
    }
    static preview(arg0, arg1) {
      return BUILTIN_58(function anon_0_preview() { /* body not rendered: F9824 */ }, this, arguments);
    }
    static pickFileAsync(arg0, arg1) {
      return BUILTIN_58(function anon_2_pickFileAsync() { /* body not rendered: F9825 */ }, this, arguments);
    }
    readableStream() {
      fileSystemReadableStreamSource = new closure_1_7.FileSystemReadableStreamSource(super_.open(closure_1_3.FileMode.ReadOnly));
      readableStream = new ReadableStream(fileSystemReadableStreamSource);
      return readableStream;
    }
    writableStream() {
      fileSystemWritableSink = new closure_1_7.FileSystemWritableSink(super_.open(closure_1_3.FileMode.WriteOnly));
      writableStream = new WritableStream(fileSystemWritableSink);
      return writableStream;
    }
    arrayBuffer() {
      return BUILTIN_58(function anon_0_arrayBuffer() { /* body not rendered: F9826 */ }, this, arguments);
    }
    json() {
      return BUILTIN_58(function anon_0_json() { /* body not rendered: F9827 */ }, this, arguments);
    }
    formData() {
      return BUILTIN_58(function anon_0_formData() { /* body not rendered: F9828 */ }, this, arguments);
    }
    stream() {
      return this.readableStream();
    }
    slice(arg0, arg1, arg2) {
      bytesSyncResult = this.bytesSync();
      items = [];
      items[0] = bytesSyncResult.slice(global, require);
      obj = { type: importDefault };
      blob = new Blob(items, obj);
      return blob;
    }
    canPreview(arg0) {
      obj = global;
      canPreview = super_.canPreview;
      if (global > null) {
        obj = {};
      }
      return canPreview(obj);
    }
    preview(arg0) {
      obj = global;
      preview = super_.preview;
      if (global > null) {
        obj = {};
      }
      return preview(obj);
    }
    upload(arg0, arg1) {
      uploadTask = new closure_1_4.UploadTask(this, global, require);
      return uploadTask.uploadAsync();
    }
    createUploadTask(arg0, arg1) {
      uploadTask = new closure_1_4.UploadTask(this, global, require);
      return uploadTask;
    }
    static createDownloadTask(arg0, arg1, arg2) {
      downloadTask = new closure_1_4.DownloadTask(global, require, importDefault);
      return downloadTask;
    }
    watch(arg0, arg1) {
      fileSystemWatcher = new closure_1_6.FileSystemWatcher(this.uri, global, require, function() { /* body not rendered: F9829 */ });
      return fileSystemWatcher;
    }
    static downloadFileAsync(arg0, arg1, arg2) {
      return BUILTIN_58(function anon_2_downloadFileAsync() { /* body not rendered: F9830 */ }, this, arguments);
    }
  }
  const prototype = File.prototype;
  Object.defineProperty(prototype, "parentDirectory", { get: function parentDirectory() { /* body not rendered: F7324 */ }, set: undefined });
  Object.defineProperty(prototype, "extension", { get: function extension() { /* body not rendered: F7325 */ }, set: undefined });
  Object.defineProperty(prototype, "name", { get: function name() { /* body not rendered: F7326 */ }, set: undefined });
  closure_13 = File;
  closure_15 = File;
  closure_14 = prototype;
  closure_8 = File;
}
