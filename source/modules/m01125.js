module.exports = function f1127(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "Directory", obj);
  const _module = require(1126);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(1127);
  closure_2 = require(1124);
  closure_3 = require(1130);
  closure_5 = undefined;
  const FileSystemDirectory = tmp4.default.FileSystemDirectory;
  class Directory extends FileSystemDirectory {
    constructor() {
      Paths = closure_1_2.Paths;
      join = Paths.join;
      items = [];
      applyArgumentsResult = HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 0);
      tmp1 = new tmp(HermesBuiltin.applyWithNewTarget(items, Paths), items, Paths);
      validatePathResult = tmp1.validatePath();
      return tmp1;
    }
    list() {
      listAsRecordsResult = super_.listAsRecords();
      return listAsRecordsResult.map(function() {
  var arg0;

  let file;
  const uri = arg0.uri;
  if (arg0.isDirectory) {
    const self3 = this;
    file = new closure_5(uri);
  } else {
    const self = this;
    const self2 = this;
    file = new closure_1.File(uri);
  }
  return file;

});
    }
    createFile(global, require) {
      file = new closure_1_1.File(super_.createFile(global, require).uri);
      return file;
    }
    createDirectory(global) {
      return new closure_1_5(super_.createDirectory(global).uri);
    }
    watch(global, require) {
      try {
        tmp = closure_1_3;
        FileSystemWatcher = closure_1_3.FileSystemWatcher;
        self = this;
      } catch (e) {
        self2 = this;
        tmp2 = require;
        tmp3 = global;
        self3 = this;
        fileSystemWatcher = new FileSystemWatcher(self.uri, global, require, function() {
  var arg0, arg1;

  let file;
  const tmp = arg1;
  if (tmp) {
    const self3 = this;
    file = new closure_5(arg0);
  } else {
    const self = this;
    const self2 = this;
    file = new closure_1.File(arg0);
  }
  return file;

});
        tmp5 = fileSystemWatcher;
        return fileSystemWatcher;
      }
      return;
    }
    static pickDirectoryAsync(global) {
      try {
        tmp2 = arguments;
        tmp = arguments;
        tmp3 = BUILTIN_58;
      } catch (e) {
        self = this;
        return tmp3(function anon_0_() { /* body not rendered: F9822 */ }, this, tmp);
      }
      return;
    }
  }
  const prototype = Directory.prototype;
  Object.defineProperty(prototype, "parentDirectory", { get: function parentDirectory() {

  const Paths = closure_2.Paths;
  return new closure_5(Paths.join(this.uri, ".."));

}, set: undefined });
  Object.defineProperty(prototype, "name", { get: function name() {

  const Paths = closure_2.Paths;
  return Paths.basename(this.uri);

}, set: undefined });
  closure_5 = Directory;
  closure_7 = Directory;
  closure_6 = prototype;
  closure_4 = Directory;
}
