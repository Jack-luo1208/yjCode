function assertScreens(arg0) {
  let screens;
  if (arg0 != null) {
    screens = arg0.screens;
  }
  if (!screens) {
    const _Error = Error;
    throw Error("You must pass a 'screens' object to 'getStateFromPath' to generate a path.");
  }
}
