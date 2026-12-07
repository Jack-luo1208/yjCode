function consoleCreateTaskStub() {
  try {
  } catch (e) {
    const obj = { run: null };
    obj.run = function run() { /* body not rendered: F7575 */ };
    return obj;
  }
}
