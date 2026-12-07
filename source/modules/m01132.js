module.exports = function f1134(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() { /* body not rendered: F7377 */ } };
  Object.defineProperty(exports, "FileSystemReadableStreamSource", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F7378 */ } };
  Object.defineProperty(exports, "FileSystemWritableSink", obj1);
  class FileSystemReadableStreamSource {
    constructor(global) {
      merged = Object.assign({ size: 1024, type: "bytes" });
      merged.handle = global;
      return merged;
    }
    cancel() {
      handle = this.handle;
      closeResult = handle.close();
      return;
    }
    pull(global) {
      return BUILTIN_58(function anon_0_pull() { /* body not rendered: F9840 */ }, this, arguments);
    }
  }
  const prototype = FileSystemReadableStreamSource.prototype;
  closure_0 = FileSystemReadableStreamSource;
  class FileSystemWritableSink {
    constructor(global) {
      obj = Object.create(new.target.prototype);
      obj.handle = global;
      return obj;
    }
    abort() {
      closeResult = this.close();
      return;
    }
    close() {
      handle = this.handle;
      closeResult = handle.close();
      return;
    }
    write(global) {
      return BUILTIN_58(function anon_0_write() { /* body not rendered: F9841 */ }, this, arguments);
    }
  }
  const prototype2 = FileSystemWritableSink.prototype;
  closure_1 = FileSystemWritableSink;
}
