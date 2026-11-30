import { Box, Tooltip } from '@mui/material';
import WarningAmberOutlinedIcon from '@mui/icons-material/WarningAmberOutlined';

export default function ResourceEligibilityIcon({ reasons }) {
    return (
        <Tooltip
            placement="right"
            title={(
                <Box component="ul" sx={{ m: 0, pl: 2, display: 'flex', flexDirection: 'column', gap: 0.5, fontSize: 12.5 }}>
                    {reasons.map((reason) => <li key={reason}>{reason}</li>)}
                </Box>
            )}
        >
            <WarningAmberOutlinedIcon
                color="warning"
                role="img"
                aria-hidden={false}
                aria-label={reasons.join(' ')}
                sx={{ fontSize: 20, flexShrink: 0, cursor: 'help' }}
            />
        </Tooltip>
    );
}
