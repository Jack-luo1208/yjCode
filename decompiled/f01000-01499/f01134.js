function f1134(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F7377 */ } };
  Object.defineProperty(arg5, "FileSystemReadableStreamSource", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F7378 */ } };
  Object.defineProperty(arg5, "FileSystemWritableSink", obj1);
  class FileSystemReadableStreamSource {
    constructor(arg0) {
      merged = Object.assign({ size: 1024, type: "bytes" });
      merged.handle = arg0;
      return merged;
    }
    cancel() {
      handle = this.handle;
      closeResult = handle.close();
      return;
    }
    pull(arg0) {
      return BUILTIN_58(function anon_0_pull() { /* body not rendered: F9840 */ }, this, arguments);
    }
  }
  const prototype = FileSystemReadableStreamSource.prototype;
  closure_0 = FileSystemReadableStreamSource;
  class FileSystemWritableSink {
    constructor(arg0) {
      obj = Object.create(new.target.prototype);
      obj.handle = arg0;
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
    write(arg0) {
      return BUILTIN_58(function anon_0_write() { /* body not rendered: F9841 */ }, this, arguments);
    }
  }
  const prototype2 = FileSystemWritableSink.prototype;
  closure_1 = FileSystemWritableSink;
}
