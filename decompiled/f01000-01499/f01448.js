function __shouldPauseOnThrow() {
  let tmp = typeof globalThis.DebuggerInternal !== "undefined";
  if (typeof globalThis.DebuggerInternal !== "undefined") {
    tmp = globalThis.DebuggerInternal.shouldPauseOnThrow === true;
  }
  return tmp;
}
