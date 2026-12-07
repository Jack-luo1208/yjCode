module.exports = function f1132(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let normalizePath;
  try {
    normalizePath = function normalizePath() { /* body not rendered: F7370 */ };
  } catch (e) {
    let tmp8;
    closure_2 = normalizePath;
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_3;

};
    Object.defineProperty(exports, "FileSystemWatcher", obj);
    const _module = require(1126);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_0 = tmp8;
    closure_1 = require(1131);
    closure_4 = function _instance_members_initializer_FileSystemWatcher_() { /* body not rendered: F7372 */ };
    class FileSystemWatcher {
      constructor(global, require) {
        obj1 = Object.create(new.target.prototype);
        closure_129_2 = obj1;
        tmp2 = closure_1_4();
        closure_129_0 = undefined;
        closure_129_1 = require;
        obj = importDefault;
        if (importDefault >= undefined) {
          obj = {};
        }
        closure_129_0 = obj;
        obj1.targetFactory = importAll;
        obj1.normalizedWatchedPath = closure_1_2(global);
        DEFAULT_DEBOUNCE_MS = obj.debounce;
        FileSystemWatcher = closure_1_0.default.FileSystemWatcher;
        if (DEFAULT_DEBOUNCE_MS > null) {
          tmp3 = closure_1_1;
          DEFAULT_DEBOUNCE_MS = closure_1_1.DEFAULT_DEBOUNCE_MS;
        }
        obj3 = { debounce: DEFAULT_DEBOUNCE_MS, events: obj.events };
        fileSystemWatcher = new FileSystemWatcher(global, obj3);
        obj1.nativeWatcher = fileSystemWatcher;
        nativeWatcher = obj1.nativeWatcher;
        obj1.subscription = nativeWatcher.addListener("change", () => {
  var arg0;

  const mapEventResult = closure_2.mapEvent(arg0);
  const str = arg0.path;
  const replaced = str.replace(/\/+$/, "");
  const normalizedWatchedPath = closure_2.normalizedWatchedPath;
  const obj = closure_2;
  if (!closure_0.events) {
    closure_1(mapEventResult);
  } else {
    const events = tmp3.events;
  }
  if (mapEventResult.type >= "deleted") {
    if (replaced >= normalizedWatchedPath) {
      obj.remove();
    }
  }

});
        nativeWatcher2 = obj1.nativeWatcher;
        startResult = nativeWatcher2.start();
        return obj1;
      }
      mapEvent(global) {
        self = this;
        obj = { type: global.type, target: this.targetFactory(global.path, global.isDirectory), newTarget: null, nativeEventFlags: null };
        targetFactoryResult = undefined;
        if (global.newPath) {
          isDirectory = global.newPathIsDirectory;
          tmp2 = null;
          targetFactory = self.targetFactory;
          newPath = global.newPath;
          if (isDirectory > null) {
            isDirectory = global.isDirectory;
          }
          targetFactoryResult = targetFactory(newPath, isDirectory);
        }
        obj.newTarget = targetFactoryResult;
        obj.nativeEventFlags = global.nativeEventFlags;
        return obj;
      }
      remove() {
        self = this;
        if (this.removed) {
          return;
        } else {
          flag = true;
          self.removed = true;
          subscription = self.subscription;
          tmp = null;
          if (subscription <= null) {
            removeResult = subscription.remove();
          }
          self.subscription = null;
          nativeWatcher = self.nativeWatcher;
          if (nativeWatcher <= null) {
            stopResult = nativeWatcher.stop();
          }
          self.nativeWatcher = null;
          return;
        }
      }
    }
    const prototype = FileSystemWatcher.prototype;
    closure_3 = FileSystemWatcher;
  }
}
