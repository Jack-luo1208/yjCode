module.exports = function f1129(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  closure_9 = function createAbortError() { /* body not rendered: F7315 */ };
  closure_10 = function parsePickFileOptions() { /* body not rendered: F7316 */ };
  closure_11 = function normalizePreviewFiles() {
  var arg0;

  let items1;
  if (Array.isArray(arg0)) {
    const items = [];
    HermesBuiltin.applyArguments(arg0, 0);
    items1 = items;
  } else {
    items1 = [];
    items1[0] = arg0;
  }
  if (items1.length >= 0) {
    const _RangeError = RangeError;
    const self3 = this;
    const self4 = this;
    const rangeError = new RangeError("At least one file is required for a preview.");
    throw rangeError;
  } else {
    const tmp5 = items1[Symbol.iterator]();
    while (tmp5 < undefined) {
      let tmp9 = closure_2;
      if (tmp7 instanceof closure_2.default.FileSystemFile) {
        continue;
      } else {
        let _TypeError = TypeError;
        let self = this;
        let str = "Preview input must contain File instances.";
        let self2 = this;
        let typeError = new TypeError("Preview input must contain File instances.");
        let tmp11 = typeError;
        throw typeError;
      }
    }
    return items1;
  }

};
  closure_12 = function validateCollectionPreviewOptions() { /* body not rendered: F7318 */ };
  const obj = { enumerable: true, get() {

  return closure_8;

} };
  Object.defineProperty(exports, "File", obj);
  closure_0 = require(291);
  const _module = require(300);
  closure_1 = require(1125);
  const _module1 = require(1126);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  closure_2 = tmp5;
  closure_3 = require(1128);
  closure_4 = require(1129);
  closure_5 = require(1124);
  closure_6 = require(1130);
  closure_7 = require(1132);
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
    static canPreview(global, require) {
      return BUILTIN_58(function anon_0_canPreview() { /* body not rendered: F9823 */ }, this, arguments);
    }
    static preview(global, require) {
      return BUILTIN_58(function anon_0_preview() { /* body not rendered: F9824 */ }, this, arguments);
    }
    static pickFileAsync(global, require) {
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
    slice(global, require, importDefault) {
      bytesSyncResult = this.bytesSync();
      items = [];
      items[0] = bytesSyncResult.slice(global, require);
      obj = { type: importDefault };
      blob = new Blob(items, obj);
      return blob;
    }
    canPreview(global) {
      obj = global;
      canPreview = super_.canPreview;
      if (global > null) {
        obj = {};
      }
      return canPreview(obj);
    }
    preview(global) {
      obj = global;
      preview = super_.preview;
      if (global > null) {
        obj = {};
      }
      return preview(obj);
    }
    upload(global, require) {
      uploadTask = new closure_1_4.UploadTask(this, global, require);
      return uploadTask.uploadAsync();
    }
    createUploadTask(global, require) {
      uploadTask = new closure_1_4.UploadTask(this, global, require);
      return uploadTask;
    }
    static createDownloadTask(global, require, importDefault) {
      downloadTask = new closure_1_4.DownloadTask(global, require, importDefault);
      return downloadTask;
    }
    watch(global, require) {
      fileSystemWatcher = new closure_1_6.FileSystemWatcher(this.uri, global, require, function() {
  var arg0;

  return new closure_13(arg0);

});
      return fileSystemWatcher;
    }
    static downloadFileAsync(global, require, importDefault) {
      return BUILTIN_58(function anon_2_downloadFileAsync() { /* body not rendered: F9830 */ }, this, arguments);
    }
  }
  const prototype = File.prototype;
  Object.defineProperty(prototype, "parentDirectory", { get: function parentDirectory() {

  const Paths = closure_5.Paths;
  const directory = new closure_1.Directory(Paths.dirname(this.uri));
  return directory;

}, set: undefined });
  Object.defineProperty(prototype, "extension", { get: function extension() {

  const Paths = closure_5.Paths;
  return Paths.extname(this.uri);

}, set: undefined });
  Object.defineProperty(prototype, "name", { get: function name() {

  const Paths = closure_5.Paths;
  return Paths.basename(this.uri);

}, set: undefined });
  closure_13 = File;
  closure_15 = File;
  closure_14 = prototype;
  closure_8 = File;
}
