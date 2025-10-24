// Vista/vhoras.kt
class VhorasFragment : Fragment() {

    private val viewModel: LogHoursViewModel by viewModels()
    // ViewBinding para acceder a las vistas de forma segura

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // El Fragmento observa el estado de la UI del ViewModel.
        // Cuando el estado cambia, la UI se actualiza automáticamente.
        lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { uiState ->
                    // Actualizar la UI basada en el estado
                    binding.predictedCropText.text = "Cultivo predicho: ${uiState.predictedCrop}"
                    binding.saveButton.isEnabled = uiState.isSaveEnabled
                    // Mostrar/ocultar ImageView, etc.
                }
            }
        }

        // El Fragmento reenvía los eventos del usuario al ViewModel.
        binding.takePhotoButton.setOnClickListener {
            // Lógica para lanzar la cámara y obtener un Bitmap
            // val photoBitmap =...
            // viewModel.onPhotoTaken(photoBitmap)
        }

        binding.saveButton.setOnClickListener {
            val hours = binding.hoursEditText.text.toString()
            viewModel.onSaveClicked(hours)
        }
    }
}
