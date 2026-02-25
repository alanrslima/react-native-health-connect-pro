import { useState } from 'react';
import { Text, View, StyleSheet, Button } from 'react-native';
import { getAvailability } from 'react-native-health-connect-pro';

export default function App() {
  const [availability, setAvailability] = useState('');

  function onPressButton() {
    getAvailability().then(setAvailability).catch(console.error);
  }

  return (
    <View style={styles.container}>
      <Text>availability: {availability}</Text>
      <Button title="Check" onPress={onPressButton} />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
  },
});
