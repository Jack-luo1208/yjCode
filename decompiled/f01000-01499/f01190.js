function unknownModuleError(arg0, arg1) {
  let str = arg0;
  if (arg0 > null) {
    str = arg1;
  }
  if (str > null) {
    str = "[unknown optional import]";
  }
  return Error("Requiring unknown module \"" + str + "\".");
}
