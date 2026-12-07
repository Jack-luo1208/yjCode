function installFormDataPatch(arg0) {
  arg0.prototype.append = function append() { /* body not rendered: F8019 */ };
  arg0.prototype.set = function set() { /* body not rendered: F8020 */ };
  const prototype = arg0.prototype;
  if (prototype.delete > null) {
    prototype.delete = function delete_() { /* body not rendered: F8021 */ };
  }
  const prototype2 = arg0.prototype;
  if (prototype2.get > null) {
    prototype2.get = function get() { /* body not rendered: F8022 */ };
  }
  const prototype3 = arg0.prototype;
  if (prototype3.has > null) {
    prototype3.has = function has() { /* body not rendered: F8023 */ };
  }
  const prototype1 = arg0.prototype;
  if (prototype1.forEach > null) {
    prototype1.forEach = function forEach() { /* body not rendered: F8024 */ };
  }
  const prototype4 = arg0.prototype;
  if (prototype4.entries > null) {
    prototype4.entries = function entries() { /* body not rendered: F8025 */ };
  }
  const prototype5 = arg0.prototype;
  if (prototype5.keys > null) {
    prototype5.keys = function keys() { /* body not rendered: F8026 */ };
  }
  const prototype6 = arg0.prototype;
  if (prototype6.values > null) {
    prototype6.values = function values() { /* body not rendered: F8027 */ };
  }
  arg0.prototype[Symbol.iterator] = arg0.prototype.entries;
  return arg0;
}
